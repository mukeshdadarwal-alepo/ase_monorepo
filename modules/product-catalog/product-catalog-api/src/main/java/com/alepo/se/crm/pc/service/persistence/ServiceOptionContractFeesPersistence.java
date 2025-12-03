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

import com.alepo.se.crm.pc.exception.NoSuchServiceOptionContractFeesException;
import com.alepo.se.crm.pc.model.ServiceOptionContractFees;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the service option contract fees service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionContractFeesUtil
 * @generated
 */
@ProviderType
public interface ServiceOptionContractFeesPersistence extends BasePersistence<ServiceOptionContractFees>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ServiceOptionContractFeesUtil} to access the service option contract fees
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this interface.
     */
    /**
     * Returns all the service option contract feeses where serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching service option contract feeses
     */
    public java.util.List<ServiceOptionContractFees> findByServiceOption(long serviceOptionIndex, long companyId);


    /**
     * Returns a range of all the service option contract feeses where serviceOptionIndex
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
     * include the default ORDER BY logic from
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @return the range of matching service option contract feeses
     */
    public java.util.List<ServiceOptionContractFees> findByServiceOption(long serviceOptionIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the service option contract feeses where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service option contract feeses
     */
    public java.util.List<ServiceOptionContractFees> findByServiceOption(long serviceOptionIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator);


    /**
     * Returns an ordered range of all the service option contract feeses where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service option contract feeses
     */
    public java.util.List<ServiceOptionContractFees> findByServiceOption(long serviceOptionIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a matching service option
     *             contract fees could not be found
     */
    public ServiceOptionContractFees findByServiceOption_First(long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws NoSuchServiceOptionContractFeesException;


    /**
     * Returns the first service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service option contract fees, or <code>null</code> if a
     *         matching service option contract fees could not be found
     */
    public ServiceOptionContractFees fetchByServiceOption_First(long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator);


    /**
     * Returns the last service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a matching service option
     *             contract fees could not be found
     */
    public ServiceOptionContractFees findByServiceOption_Last(long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws NoSuchServiceOptionContractFeesException;


    /**
     * Returns the last service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service option contract fees, or <code>null</code> if a
     *         matching service option contract fees could not be found
     */
    public ServiceOptionContractFees fetchByServiceOption_Last(long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator);


    /**
     * Returns the service option contract feeses before and after the current service
     * option contract fees in the ordered set where serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionContractFeeIndex the primary key of the current service option
     *            contract fees
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a service option contract fees
     *             with the primary key could not be found
     */
    public ServiceOptionContractFees[] findByServiceOption_PrevAndNext(long serviceOptionContractFeeIndex, long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws NoSuchServiceOptionContractFeesException;


    /**
     * Removes all the service option contract feeses where serviceOptionIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    public void removeByServiceOption(long serviceOptionIndex, long companyId);


    /**
     * Returns the number of service option contract feeses where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching service option contract feeses
     */
    public int countByServiceOption(long serviceOptionIndex, long companyId);


    /**
     * Returns all the service option contract feeses where serviceOptionIndex = &#63; and
     * feeTypeIndex = &#63; and contractIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @return the matching service option contract feeses
     */
    public java.util.List<ServiceOptionContractFees> findByContractSpecificFee(long serviceOptionIndex, long feeTypeIndex, long contractIndex,
            long companyId);


    /**
     * Returns a range of all the service option contract feeses where serviceOptionIndex
     * = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @return the range of matching service option contract feeses
     */
    public java.util.List<ServiceOptionContractFees> findByContractSpecificFee(long serviceOptionIndex, long feeTypeIndex, long contractIndex,
            long companyId, int start, int end);


    /**
     * Returns an ordered range of all the service option contract feeses where
     * serviceOptionIndex = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and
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
     * include the default ORDER BY logic from
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service option contract feeses
     */
    public java.util.List<ServiceOptionContractFees> findByContractSpecificFee(long serviceOptionIndex, long feeTypeIndex, long contractIndex,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator);


    /**
     * Returns an ordered range of all the service option contract feeses where
     * serviceOptionIndex = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and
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
     * include the default ORDER BY logic from
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service option contract feeses
     */
    public java.util.List<ServiceOptionContractFees> findByContractSpecificFee(long serviceOptionIndex, long feeTypeIndex, long contractIndex,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator,
            boolean useFinderCache);


    /**
     * Returns the first service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a matching service option
     *             contract fees could not be found
     */
    public ServiceOptionContractFees findByContractSpecificFee_First(long serviceOptionIndex, long feeTypeIndex, long contractIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws NoSuchServiceOptionContractFeesException;


    /**
     * Returns the first service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service option contract fees, or <code>null</code> if a
     *         matching service option contract fees could not be found
     */
    public ServiceOptionContractFees fetchByContractSpecificFee_First(long serviceOptionIndex, long feeTypeIndex, long contractIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator);


    /**
     * Returns the last service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a matching service option
     *             contract fees could not be found
     */
    public ServiceOptionContractFees findByContractSpecificFee_Last(long serviceOptionIndex, long feeTypeIndex, long contractIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws NoSuchServiceOptionContractFeesException;


    /**
     * Returns the last service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service option contract fees, or <code>null</code> if a
     *         matching service option contract fees could not be found
     */
    public ServiceOptionContractFees fetchByContractSpecificFee_Last(long serviceOptionIndex, long feeTypeIndex, long contractIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator);


    /**
     * Returns the service option contract feeses before and after the current service
     * option contract fees in the ordered set where serviceOptionIndex = &#63; and
     * feeTypeIndex = &#63; and contractIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionContractFeeIndex the primary key of the current service option
     *            contract fees
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a service option contract fees
     *             with the primary key could not be found
     */
    public ServiceOptionContractFees[] findByContractSpecificFee_PrevAndNext(long serviceOptionContractFeeIndex, long serviceOptionIndex,
            long feeTypeIndex, long contractIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws NoSuchServiceOptionContractFeesException;


    /**
     * Removes all the service option contract feeses where serviceOptionIndex = &#63; and
     * feeTypeIndex = &#63; and contractIndex = &#63; and companyId = &#63; from the
     * database.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     */
    public void removeByContractSpecificFee(long serviceOptionIndex, long feeTypeIndex, long contractIndex, long companyId);


    /**
     * Returns the number of service option contract feeses where serviceOptionIndex =
     * &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @return the number of matching service option contract feeses
     */
    public int countByContractSpecificFee(long serviceOptionIndex, long feeTypeIndex, long contractIndex, long companyId);


    /**
     * Returns all the service option contract feeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching service option contract feeses
     */
    public java.util.List<ServiceOptionContractFees> findByCompanyId(long companyId);


    /**
     * Returns a range of all the service option contract feeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @return the range of matching service option contract feeses
     */
    public java.util.List<ServiceOptionContractFees> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the service option contract feeses where companyId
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
     * include the default ORDER BY logic from
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service option contract feeses
     */
    public java.util.List<ServiceOptionContractFees> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator);


    /**
     * Returns an ordered range of all the service option contract feeses where companyId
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
     * include the default ORDER BY logic from
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service option contract feeses
     */
    public java.util.List<ServiceOptionContractFees> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first service option contract fees in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a matching service option
     *             contract fees could not be found
     */
    public ServiceOptionContractFees findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws NoSuchServiceOptionContractFeesException;


    /**
     * Returns the first service option contract fees in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service option contract fees, or <code>null</code> if a
     *         matching service option contract fees could not be found
     */
    public ServiceOptionContractFees fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator);


    /**
     * Returns the last service option contract fees in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a matching service option
     *             contract fees could not be found
     */
    public ServiceOptionContractFees findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws NoSuchServiceOptionContractFeesException;


    /**
     * Returns the last service option contract fees in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service option contract fees, or <code>null</code> if a
     *         matching service option contract fees could not be found
     */
    public ServiceOptionContractFees fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator);


    /**
     * Returns the service option contract feeses before and after the current service
     * option contract fees in the ordered set where companyId = &#63;.
     *
     * @param serviceOptionContractFeeIndex the primary key of the current service option
     *            contract fees
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a service option contract fees
     *             with the primary key could not be found
     */
    public ServiceOptionContractFees[] findByCompanyId_PrevAndNext(long serviceOptionContractFeeIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws NoSuchServiceOptionContractFeesException;


    /**
     * Removes all the service option contract feeses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of service option contract feeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching service option contract feeses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the service option contract fees in the entity cache if it is enabled.
     *
     * @param serviceOptionContractFees the service option contract fees
     */
    public void cacheResult(ServiceOptionContractFees serviceOptionContractFees);


    /**
     * Caches the service option contract feeses in the entity cache if it is enabled.
     *
     * @param serviceOptionContractFeeses the service option contract feeses
     */
    public void cacheResult(java.util.List<ServiceOptionContractFees> serviceOptionContractFeeses);


    /**
     * Creates a new service option contract fees with the primary key. Does not add the
     * service option contract fees to the database.
     *
     * @param serviceOptionContractFeeIndex the primary key for the new service option
     *            contract fees
     * @return the new service option contract fees
     */
    public ServiceOptionContractFees create(long serviceOptionContractFeeIndex);


    /**
     * Removes the service option contract fees with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param serviceOptionContractFeeIndex the primary key of the service option contract
     *            fees
     * @return the service option contract fees that was removed
     * @throws NoSuchServiceOptionContractFeesException if a service option contract fees
     *             with the primary key could not be found
     */
    public ServiceOptionContractFees remove(long serviceOptionContractFeeIndex) throws NoSuchServiceOptionContractFeesException;


    public ServiceOptionContractFees updateImpl(ServiceOptionContractFees serviceOptionContractFees);


    /**
     * Returns the service option contract fees with the primary key or throws a
     * <code>NoSuchServiceOptionContractFeesException</code> if it could not be found.
     *
     * @param serviceOptionContractFeeIndex the primary key of the service option contract
     *            fees
     * @return the service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a service option contract fees
     *             with the primary key could not be found
     */
    public ServiceOptionContractFees findByPrimaryKey(long serviceOptionContractFeeIndex) throws NoSuchServiceOptionContractFeesException;


    /**
     * Returns the service option contract fees with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param serviceOptionContractFeeIndex the primary key of the service option contract
     *            fees
     * @return the service option contract fees, or <code>null</code> if a service option
     *         contract fees with the primary key could not be found
     */
    public ServiceOptionContractFees fetchByPrimaryKey(long serviceOptionContractFeeIndex);


    /**
     * Returns all the service option contract feeses.
     *
     * @return the service option contract feeses
     */
    public java.util.List<ServiceOptionContractFees> findAll();


    /**
     * Returns a range of all the service option contract feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @return the range of service option contract feeses
     */
    public java.util.List<ServiceOptionContractFees> findAll(int start, int end);


    /**
     * Returns an ordered range of all the service option contract feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of service option contract feeses
     */
    public java.util.List<ServiceOptionContractFees> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator);


    /**
     * Returns an ordered range of all the service option contract feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of service option contract feeses
     */
    public java.util.List<ServiceOptionContractFees> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionContractFees> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the service option contract feeses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of service option contract feeses.
     *
     * @return the number of service option contract feeses
     */
    public int countAll();
}