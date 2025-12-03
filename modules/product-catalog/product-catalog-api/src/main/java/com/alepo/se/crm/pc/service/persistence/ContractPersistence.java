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

import com.alepo.se.crm.pc.exception.NoSuchContractException;
import com.alepo.se.crm.pc.model.Contract;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the contract service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ContractUtil
 * @generated
 */
@ProviderType
public interface ContractPersistence extends BasePersistence<Contract>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link ContractUtil}
     * to access the contract persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the contract where name = &#63; and companyId = &#63; or throws a
     * <code>NoSuchContractException</code> if it could not be found.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the matching contract
     * @throws NoSuchContractException if a matching contract could not be found
     */
    public Contract findByName(String name, long companyId) throws NoSuchContractException;


    /**
     * Returns the contract where name = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the matching contract, or <code>null</code> if a matching contract could
     *         not be found
     */
    public Contract fetchByName(String name, long companyId);


    /**
     * Returns the contract where name = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param name the name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching contract, or <code>null</code> if a matching contract could
     *         not be found
     */
    public Contract fetchByName(String name, long companyId, boolean useFinderCache);


    /**
     * Removes the contract where name = &#63; and companyId = &#63; from the database.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the contract that was removed
     */
    public Contract removeByName(String name, long companyId) throws NoSuchContractException;


    /**
     * Returns the number of contracts where name = &#63; and companyId = &#63;.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the number of matching contracts
     */
    public int countByName(String name, long companyId);


    /**
     * Returns all the contracts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching contracts
     */
    public java.util.List<Contract> findByCompanyId(long companyId);


    /**
     * Returns a range of all the contracts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ContractModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of contracts
     * @param end the upper bound of the range of contracts (not inclusive)
     * @return the range of matching contracts
     */
    public java.util.List<Contract> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the contracts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ContractModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of contracts
     * @param end the upper bound of the range of contracts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching contracts
     */
    public java.util.List<Contract> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Contract> orderByComparator);


    /**
     * Returns an ordered range of all the contracts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ContractModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of contracts
     * @param end the upper bound of the range of contracts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching contracts
     */
    public java.util.List<Contract> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Contract> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first contract in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching contract
     * @throws NoSuchContractException if a matching contract could not be found
     */
    public Contract findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Contract> orderByComparator)
            throws NoSuchContractException;


    /**
     * Returns the first contract in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching contract, or <code>null</code> if a matching contract
     *         could not be found
     */
    public Contract fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Contract> orderByComparator);


    /**
     * Returns the last contract in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching contract
     * @throws NoSuchContractException if a matching contract could not be found
     */
    public Contract findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Contract> orderByComparator)
            throws NoSuchContractException;


    /**
     * Returns the last contract in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching contract, or <code>null</code> if a matching contract
     *         could not be found
     */
    public Contract fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Contract> orderByComparator);


    /**
     * Returns the contracts before and after the current contract in the ordered set
     * where companyId = &#63;.
     *
     * @param contractIndex the primary key of the current contract
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next contract
     * @throws NoSuchContractException if a contract with the primary key could not be
     *             found
     */
    public Contract[] findByCompanyId_PrevAndNext(long contractIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Contract> orderByComparator) throws NoSuchContractException;


    /**
     * Removes all the contracts where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of contracts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching contracts
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the contract in the entity cache if it is enabled.
     *
     * @param contract the contract
     */
    public void cacheResult(Contract contract);


    /**
     * Caches the contracts in the entity cache if it is enabled.
     *
     * @param contracts the contracts
     */
    public void cacheResult(java.util.List<Contract> contracts);


    /**
     * Creates a new contract with the primary key. Does not add the contract to the
     * database.
     *
     * @param contractIndex the primary key for the new contract
     * @return the new contract
     */
    public Contract create(long contractIndex);


    /**
     * Removes the contract with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param contractIndex the primary key of the contract
     * @return the contract that was removed
     * @throws NoSuchContractException if a contract with the primary key could not be
     *             found
     */
    public Contract remove(long contractIndex) throws NoSuchContractException;


    public Contract updateImpl(Contract contract);


    /**
     * Returns the contract with the primary key or throws a
     * <code>NoSuchContractException</code> if it could not be found.
     *
     * @param contractIndex the primary key of the contract
     * @return the contract
     * @throws NoSuchContractException if a contract with the primary key could not be
     *             found
     */
    public Contract findByPrimaryKey(long contractIndex) throws NoSuchContractException;


    /**
     * Returns the contract with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param contractIndex the primary key of the contract
     * @return the contract, or <code>null</code> if a contract with the primary key could
     *         not be found
     */
    public Contract fetchByPrimaryKey(long contractIndex);


    /**
     * Returns all the contracts.
     *
     * @return the contracts
     */
    public java.util.List<Contract> findAll();


    /**
     * Returns a range of all the contracts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ContractModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of contracts
     * @param end the upper bound of the range of contracts (not inclusive)
     * @return the range of contracts
     */
    public java.util.List<Contract> findAll(int start, int end);


    /**
     * Returns an ordered range of all the contracts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ContractModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of contracts
     * @param end the upper bound of the range of contracts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of contracts
     */
    public java.util.List<Contract> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Contract> orderByComparator);


    /**
     * Returns an ordered range of all the contracts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ContractModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of contracts
     * @param end the upper bound of the range of contracts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of contracts
     */
    public java.util.List<Contract> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Contract> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the contracts from the database.
     */
    public void removeAll();


    /**
     * Returns the number of contracts.
     *
     * @return the number of contracts
     */
    public int countAll();
}