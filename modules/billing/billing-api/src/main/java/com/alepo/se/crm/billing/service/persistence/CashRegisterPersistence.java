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

import com.alepo.se.crm.billing.exception.NoSuchCashRegisterException;
import com.alepo.se.crm.billing.model.CashRegister;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the cash register service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CashRegisterUtil
 * @generated
 */
@ProviderType
public interface CashRegisterPersistence extends BasePersistence<CashRegister>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * CashRegisterUtil} to access the cash register persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the cash register where assignedTo = &#63; and companyId = &#63; or throws
     * a <code>NoSuchCashRegisterException</code> if it could not be found.
     *
     * @param assignedTo the assigned to
     * @param companyId the company ID
     * @return the matching cash register
     * @throws NoSuchCashRegisterException if a matching cash register could not be found
     */
    public CashRegister findByAssignedTo(String assignedTo, long companyId) throws NoSuchCashRegisterException;


    /**
     * Returns the cash register where assignedTo = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param assignedTo the assigned to
     * @param companyId the company ID
     * @return the matching cash register, or <code>null</code> if a matching cash
     *         register could not be found
     */
    public CashRegister fetchByAssignedTo(String assignedTo, long companyId);


    /**
     * Returns the cash register where assignedTo = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param assignedTo the assigned to
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching cash register, or <code>null</code> if a matching cash
     *         register could not be found
     */
    public CashRegister fetchByAssignedTo(String assignedTo, long companyId, boolean useFinderCache);


    /**
     * Removes the cash register where assignedTo = &#63; and companyId = &#63; from the
     * database.
     *
     * @param assignedTo the assigned to
     * @param companyId the company ID
     * @return the cash register that was removed
     */
    public CashRegister removeByAssignedTo(String assignedTo, long companyId) throws NoSuchCashRegisterException;


    /**
     * Returns the number of cash registers where assignedTo = &#63; and companyId =
     * &#63;.
     *
     * @param assignedTo the assigned to
     * @param companyId the company ID
     * @return the number of matching cash registers
     */
    public int countByAssignedTo(String assignedTo, long companyId);


    /**
     * Returns all the cash registers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching cash registers
     */
    public java.util.List<CashRegister> findByCompanyId(long companyId);


    /**
     * Returns a range of all the cash registers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cash registers
     * @param end the upper bound of the range of cash registers (not inclusive)
     * @return the range of matching cash registers
     */
    public java.util.List<CashRegister> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the cash registers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cash registers
     * @param end the upper bound of the range of cash registers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching cash registers
     */
    public java.util.List<CashRegister> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegister> orderByComparator);


    /**
     * Returns an ordered range of all the cash registers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cash registers
     * @param end the upper bound of the range of cash registers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching cash registers
     */
    public java.util.List<CashRegister> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegister> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first cash register in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cash register
     * @throws NoSuchCashRegisterException if a matching cash register could not be found
     */
    public CashRegister findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<CashRegister> orderByComparator)
            throws NoSuchCashRegisterException;


    /**
     * Returns the first cash register in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cash register, or <code>null</code> if a matching cash
     *         register could not be found
     */
    public CashRegister fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<CashRegister> orderByComparator);


    /**
     * Returns the last cash register in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cash register
     * @throws NoSuchCashRegisterException if a matching cash register could not be found
     */
    public CashRegister findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<CashRegister> orderByComparator)
            throws NoSuchCashRegisterException;


    /**
     * Returns the last cash register in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cash register, or <code>null</code> if a matching cash
     *         register could not be found
     */
    public CashRegister fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<CashRegister> orderByComparator);


    /**
     * Returns the cash registers before and after the current cash register in the
     * ordered set where companyId = &#63;.
     *
     * @param cashRegisterIndex the primary key of the current cash register
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next cash register
     * @throws NoSuchCashRegisterException if a cash register with the primary key could
     *             not be found
     */
    public CashRegister[] findByCompanyId_PrevAndNext(long cashRegisterIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CashRegister> orderByComparator) throws NoSuchCashRegisterException;


    /**
     * Removes all the cash registers where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of cash registers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching cash registers
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the cash register in the entity cache if it is enabled.
     *
     * @param cashRegister the cash register
     */
    public void cacheResult(CashRegister cashRegister);


    /**
     * Caches the cash registers in the entity cache if it is enabled.
     *
     * @param cashRegisters the cash registers
     */
    public void cacheResult(java.util.List<CashRegister> cashRegisters);


    /**
     * Creates a new cash register with the primary key. Does not add the cash register to
     * the database.
     *
     * @param cashRegisterIndex the primary key for the new cash register
     * @return the new cash register
     */
    public CashRegister create(long cashRegisterIndex);


    /**
     * Removes the cash register with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param cashRegisterIndex the primary key of the cash register
     * @return the cash register that was removed
     * @throws NoSuchCashRegisterException if a cash register with the primary key could
     *             not be found
     */
    public CashRegister remove(long cashRegisterIndex) throws NoSuchCashRegisterException;


    public CashRegister updateImpl(CashRegister cashRegister);


    /**
     * Returns the cash register with the primary key or throws a
     * <code>NoSuchCashRegisterException</code> if it could not be found.
     *
     * @param cashRegisterIndex the primary key of the cash register
     * @return the cash register
     * @throws NoSuchCashRegisterException if a cash register with the primary key could
     *             not be found
     */
    public CashRegister findByPrimaryKey(long cashRegisterIndex) throws NoSuchCashRegisterException;


    /**
     * Returns the cash register with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param cashRegisterIndex the primary key of the cash register
     * @return the cash register, or <code>null</code> if a cash register with the primary
     *         key could not be found
     */
    public CashRegister fetchByPrimaryKey(long cashRegisterIndex);


    /**
     * Returns all the cash registers.
     *
     * @return the cash registers
     */
    public java.util.List<CashRegister> findAll();


    /**
     * Returns a range of all the cash registers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash registers
     * @param end the upper bound of the range of cash registers (not inclusive)
     * @return the range of cash registers
     */
    public java.util.List<CashRegister> findAll(int start, int end);


    /**
     * Returns an ordered range of all the cash registers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash registers
     * @param end the upper bound of the range of cash registers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of cash registers
     */
    public java.util.List<CashRegister> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<CashRegister> orderByComparator);


    /**
     * Returns an ordered range of all the cash registers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash registers
     * @param end the upper bound of the range of cash registers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of cash registers
     */
    public java.util.List<CashRegister> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<CashRegister> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the cash registers from the database.
     */
    public void removeAll();


    /**
     * Returns the number of cash registers.
     *
     * @return the number of cash registers
     */
    public int countAll();
}