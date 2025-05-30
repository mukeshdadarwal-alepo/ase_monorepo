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

import com.alepo.se.crm.pc.exception.NoSuchServiceAllowanceException;
import com.alepo.se.crm.pc.model.ServiceAllowance;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the service allowance service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceAllowanceUtil
 * @generated
 */
@ProviderType
public interface ServiceAllowancePersistence extends BasePersistence<ServiceAllowance>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ServiceAllowanceUtil} to access the service allowance persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the service allowances where serviceOptionIndex = &#63; and companyId =
     * &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching service allowances
     */
    public java.util.List<ServiceAllowance> findByServiceOptionIndex(long serviceOptionIndex, long companyId);


    /**
     * Returns a range of all the service allowances where serviceOptionIndex = &#63; and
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
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @return the range of matching service allowances
     */
    public java.util.List<ServiceAllowance> findByServiceOptionIndex(long serviceOptionIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the service allowances where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service allowances
     */
    public java.util.List<ServiceAllowance> findByServiceOptionIndex(long serviceOptionIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator);


    /**
     * Returns an ordered range of all the service allowances where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service allowances
     */
    public java.util.List<ServiceAllowance> findByServiceOptionIndex(long serviceOptionIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first service allowance in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service allowance
     * @throws NoSuchServiceAllowanceException if a matching service allowance could not
     *             be found
     */
    public ServiceAllowance findByServiceOptionIndex_First(long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator) throws NoSuchServiceAllowanceException;


    /**
     * Returns the first service allowance in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service allowance, or <code>null</code> if a matching
     *         service allowance could not be found
     */
    public ServiceAllowance fetchByServiceOptionIndex_First(long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator);


    /**
     * Returns the last service allowance in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service allowance
     * @throws NoSuchServiceAllowanceException if a matching service allowance could not
     *             be found
     */
    public ServiceAllowance findByServiceOptionIndex_Last(long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator) throws NoSuchServiceAllowanceException;


    /**
     * Returns the last service allowance in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service allowance, or <code>null</code> if a matching
     *         service allowance could not be found
     */
    public ServiceAllowance fetchByServiceOptionIndex_Last(long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator);


    /**
     * Returns the service allowances before and after the current service allowance in
     * the ordered set where serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param ServiceAllowanceIndex the primary key of the current service allowance
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service allowance
     * @throws NoSuchServiceAllowanceException if a service allowance with the primary key
     *             could not be found
     */
    public ServiceAllowance[] findByServiceOptionIndex_PrevAndNext(long ServiceAllowanceIndex, long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator) throws NoSuchServiceAllowanceException;


    /**
     * Removes all the service allowances where serviceOptionIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    public void removeByServiceOptionIndex(long serviceOptionIndex, long companyId);


    /**
     * Returns the number of service allowances where serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching service allowances
     */
    public int countByServiceOptionIndex(long serviceOptionIndex, long companyId);


    /**
     * Returns all the service allowances where serviceOptionIndex = &#63; and
     * bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching service allowances
     */
    public java.util.List<ServiceAllowance> findByServiceOptionAndBankType(long serviceOptionIndex, long bankTypeIndex, long companyId);


    /**
     * Returns a range of all the service allowances where serviceOptionIndex = &#63; and
     * bankTypeIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @return the range of matching service allowances
     */
    public java.util.List<ServiceAllowance> findByServiceOptionAndBankType(long serviceOptionIndex, long bankTypeIndex, long companyId, int start,
            int end);


    /**
     * Returns an ordered range of all the service allowances where serviceOptionIndex =
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service allowances
     */
    public java.util.List<ServiceAllowance> findByServiceOptionAndBankType(long serviceOptionIndex, long bankTypeIndex, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator);


    /**
     * Returns an ordered range of all the service allowances where serviceOptionIndex =
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service allowances
     */
    public java.util.List<ServiceAllowance> findByServiceOptionAndBankType(long serviceOptionIndex, long bankTypeIndex, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first service allowance in the ordered set where serviceOptionIndex =
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service allowance
     * @throws NoSuchServiceAllowanceException if a matching service allowance could not
     *             be found
     */
    public ServiceAllowance findByServiceOptionAndBankType_First(long serviceOptionIndex, long bankTypeIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator) throws NoSuchServiceAllowanceException;


    /**
     * Returns the first service allowance in the ordered set where serviceOptionIndex =
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service allowance, or <code>null</code> if a matching
     *         service allowance could not be found
     */
    public ServiceAllowance fetchByServiceOptionAndBankType_First(long serviceOptionIndex, long bankTypeIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator);


    /**
     * Returns the last service allowance in the ordered set where serviceOptionIndex =
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service allowance
     * @throws NoSuchServiceAllowanceException if a matching service allowance could not
     *             be found
     */
    public ServiceAllowance findByServiceOptionAndBankType_Last(long serviceOptionIndex, long bankTypeIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator) throws NoSuchServiceAllowanceException;


    /**
     * Returns the last service allowance in the ordered set where serviceOptionIndex =
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service allowance, or <code>null</code> if a matching
     *         service allowance could not be found
     */
    public ServiceAllowance fetchByServiceOptionAndBankType_Last(long serviceOptionIndex, long bankTypeIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator);


    /**
     * Returns the service allowances before and after the current service allowance in
     * the ordered set where serviceOptionIndex = &#63; and bankTypeIndex = &#63; and
     * companyId = &#63;.
     *
     * @param ServiceAllowanceIndex the primary key of the current service allowance
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service allowance
     * @throws NoSuchServiceAllowanceException if a service allowance with the primary key
     *             could not be found
     */
    public ServiceAllowance[] findByServiceOptionAndBankType_PrevAndNext(long ServiceAllowanceIndex, long serviceOptionIndex, long bankTypeIndex,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator)
            throws NoSuchServiceAllowanceException;


    /**
     * Removes all the service allowances where serviceOptionIndex = &#63; and
     * bankTypeIndex = &#63; and companyId = &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     */
    public void removeByServiceOptionAndBankType(long serviceOptionIndex, long bankTypeIndex, long companyId);


    /**
     * Returns the number of service allowances where serviceOptionIndex = &#63; and
     * bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the number of matching service allowances
     */
    public int countByServiceOptionAndBankType(long serviceOptionIndex, long bankTypeIndex, long companyId);


    /**
     * Returns all the service allowances where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching service allowances
     */
    public java.util.List<ServiceAllowance> findByCompanyId(long companyId);


    /**
     * Returns a range of all the service allowances where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @return the range of matching service allowances
     */
    public java.util.List<ServiceAllowance> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the service allowances where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service allowances
     */
    public java.util.List<ServiceAllowance> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator);


    /**
     * Returns an ordered range of all the service allowances where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service allowances
     */
    public java.util.List<ServiceAllowance> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first service allowance in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service allowance
     * @throws NoSuchServiceAllowanceException if a matching service allowance could not
     *             be found
     */
    public ServiceAllowance findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator) throws NoSuchServiceAllowanceException;


    /**
     * Returns the first service allowance in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service allowance, or <code>null</code> if a matching
     *         service allowance could not be found
     */
    public ServiceAllowance fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator);


    /**
     * Returns the last service allowance in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service allowance
     * @throws NoSuchServiceAllowanceException if a matching service allowance could not
     *             be found
     */
    public ServiceAllowance findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator)
            throws NoSuchServiceAllowanceException;


    /**
     * Returns the last service allowance in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service allowance, or <code>null</code> if a matching
     *         service allowance could not be found
     */
    public ServiceAllowance fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator);


    /**
     * Returns the service allowances before and after the current service allowance in
     * the ordered set where companyId = &#63;.
     *
     * @param ServiceAllowanceIndex the primary key of the current service allowance
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service allowance
     * @throws NoSuchServiceAllowanceException if a service allowance with the primary key
     *             could not be found
     */
    public ServiceAllowance[] findByCompanyId_PrevAndNext(long ServiceAllowanceIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator) throws NoSuchServiceAllowanceException;


    /**
     * Removes all the service allowances where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of service allowances where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching service allowances
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the service allowance in the entity cache if it is enabled.
     *
     * @param serviceAllowance the service allowance
     */
    public void cacheResult(ServiceAllowance serviceAllowance);


    /**
     * Caches the service allowances in the entity cache if it is enabled.
     *
     * @param serviceAllowances the service allowances
     */
    public void cacheResult(java.util.List<ServiceAllowance> serviceAllowances);


    /**
     * Creates a new service allowance with the primary key. Does not add the service
     * allowance to the database.
     *
     * @param ServiceAllowanceIndex the primary key for the new service allowance
     * @return the new service allowance
     */
    public ServiceAllowance create(long ServiceAllowanceIndex);


    /**
     * Removes the service allowance with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param ServiceAllowanceIndex the primary key of the service allowance
     * @return the service allowance that was removed
     * @throws NoSuchServiceAllowanceException if a service allowance with the primary key
     *             could not be found
     */
    public ServiceAllowance remove(long ServiceAllowanceIndex) throws NoSuchServiceAllowanceException;


    public ServiceAllowance updateImpl(ServiceAllowance serviceAllowance);


    /**
     * Returns the service allowance with the primary key or throws a
     * <code>NoSuchServiceAllowanceException</code> if it could not be found.
     *
     * @param ServiceAllowanceIndex the primary key of the service allowance
     * @return the service allowance
     * @throws NoSuchServiceAllowanceException if a service allowance with the primary key
     *             could not be found
     */
    public ServiceAllowance findByPrimaryKey(long ServiceAllowanceIndex) throws NoSuchServiceAllowanceException;


    /**
     * Returns the service allowance with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param ServiceAllowanceIndex the primary key of the service allowance
     * @return the service allowance, or <code>null</code> if a service allowance with the
     *         primary key could not be found
     */
    public ServiceAllowance fetchByPrimaryKey(long ServiceAllowanceIndex);


    /**
     * Returns all the service allowances.
     *
     * @return the service allowances
     */
    public java.util.List<ServiceAllowance> findAll();


    /**
     * Returns a range of all the service allowances.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @return the range of service allowances
     */
    public java.util.List<ServiceAllowance> findAll(int start, int end);


    /**
     * Returns an ordered range of all the service allowances.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of service allowances
     */
    public java.util.List<ServiceAllowance> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator);


    /**
     * Returns an ordered range of all the service allowances.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of service allowances
     */
    public java.util.List<ServiceAllowance> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceAllowance> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the service allowances from the database.
     */
    public void removeAll();


    /**
     * Returns the number of service allowances.
     *
     * @return the number of service allowances
     */
    public int countAll();
}