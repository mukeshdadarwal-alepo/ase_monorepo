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

import com.alepo.se.crm.pc.model.Contract;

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
 * The persistence utility for the contract service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.ContractPersistenceImpl</code> and
 * provides direct access to the database for CRUD operations. This utility should only be
 * used by the service layer, as it must operate within a transaction. Never access this
 * utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ContractPersistence
 * @generated
 */
public class ContractUtil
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
    public static void clearCache(Contract contract)
    {
        getPersistence().clearCache(contract);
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
    public static Map<Serializable, Contract> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<Contract> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<Contract> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<Contract> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<Contract> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static Contract update(Contract contract)
    {
        return getPersistence().update(contract);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static Contract update(Contract contract, ServiceContext serviceContext)
    {
        return getPersistence().update(contract, serviceContext);
    }


    /**
     * Returns the contract where name = &#63; and companyId = &#63; or throws a
     * <code>NoSuchContractException</code> if it could not be found.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the matching contract
     * @throws NoSuchContractException if a matching contract could not be found
     */
    public static Contract findByName(String name, long companyId) throws com.alepo.se.crm.pc.exception.NoSuchContractException
    {
        return getPersistence().findByName(name, companyId);
    }


    /**
     * Returns the contract where name = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the matching contract, or <code>null</code> if a matching contract could
     *         not be found
     */
    public static Contract fetchByName(String name, long companyId)
    {
        return getPersistence().fetchByName(name, companyId);
    }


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
    public static Contract fetchByName(String name, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByName(name, companyId, useFinderCache);
    }


    /**
     * Removes the contract where name = &#63; and companyId = &#63; from the database.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the contract that was removed
     */
    public static Contract removeByName(String name, long companyId) throws com.alepo.se.crm.pc.exception.NoSuchContractException
    {
        return getPersistence().removeByName(name, companyId);
    }


    /**
     * Returns the number of contracts where name = &#63; and companyId = &#63;.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the number of matching contracts
     */
    public static int countByName(String name, long companyId)
    {
        return getPersistence().countByName(name, companyId);
    }


    /**
     * Returns all the contracts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching contracts
     */
    public static List<Contract> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<Contract> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<Contract> findByCompanyId(long companyId, int start, int end, OrderByComparator<Contract> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<Contract> findByCompanyId(long companyId, int start, int end, OrderByComparator<Contract> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first contract in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching contract
     * @throws NoSuchContractException if a matching contract could not be found
     */
    public static Contract findByCompanyId_First(long companyId, OrderByComparator<Contract> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchContractException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first contract in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching contract, or <code>null</code> if a matching contract
     *         could not be found
     */
    public static Contract fetchByCompanyId_First(long companyId, OrderByComparator<Contract> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last contract in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching contract
     * @throws NoSuchContractException if a matching contract could not be found
     */
    public static Contract findByCompanyId_Last(long companyId, OrderByComparator<Contract> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchContractException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last contract in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching contract, or <code>null</code> if a matching contract
     *         could not be found
     */
    public static Contract fetchByCompanyId_Last(long companyId, OrderByComparator<Contract> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static Contract[] findByCompanyId_PrevAndNext(long contractIndex, long companyId, OrderByComparator<Contract> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchContractException
    {
        return getPersistence().findByCompanyId_PrevAndNext(contractIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the contracts where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of contracts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching contracts
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the contract in the entity cache if it is enabled.
     *
     * @param contract the contract
     */
    public static void cacheResult(Contract contract)
    {
        getPersistence().cacheResult(contract);
    }


    /**
     * Caches the contracts in the entity cache if it is enabled.
     *
     * @param contracts the contracts
     */
    public static void cacheResult(List<Contract> contracts)
    {
        getPersistence().cacheResult(contracts);
    }


    /**
     * Creates a new contract with the primary key. Does not add the contract to the
     * database.
     *
     * @param contractIndex the primary key for the new contract
     * @return the new contract
     */
    public static Contract create(long contractIndex)
    {
        return getPersistence().create(contractIndex);
    }


    /**
     * Removes the contract with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param contractIndex the primary key of the contract
     * @return the contract that was removed
     * @throws NoSuchContractException if a contract with the primary key could not be
     *             found
     */
    public static Contract remove(long contractIndex) throws com.alepo.se.crm.pc.exception.NoSuchContractException
    {
        return getPersistence().remove(contractIndex);
    }


    public static Contract updateImpl(Contract contract)
    {
        return getPersistence().updateImpl(contract);
    }


    /**
     * Returns the contract with the primary key or throws a
     * <code>NoSuchContractException</code> if it could not be found.
     *
     * @param contractIndex the primary key of the contract
     * @return the contract
     * @throws NoSuchContractException if a contract with the primary key could not be
     *             found
     */
    public static Contract findByPrimaryKey(long contractIndex) throws com.alepo.se.crm.pc.exception.NoSuchContractException
    {
        return getPersistence().findByPrimaryKey(contractIndex);
    }


    /**
     * Returns the contract with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param contractIndex the primary key of the contract
     * @return the contract, or <code>null</code> if a contract with the primary key could
     *         not be found
     */
    public static Contract fetchByPrimaryKey(long contractIndex)
    {
        return getPersistence().fetchByPrimaryKey(contractIndex);
    }


    /**
     * Returns all the contracts.
     *
     * @return the contracts
     */
    public static List<Contract> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<Contract> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<Contract> findAll(int start, int end, OrderByComparator<Contract> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<Contract> findAll(int start, int end, OrderByComparator<Contract> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the contracts from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of contracts.
     *
     * @return the number of contracts
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ContractPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ContractPersistence, ContractPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ContractPersistence.class);
        ServiceTracker<ContractPersistence, ContractPersistence> serviceTracker = new ServiceTracker<ContractPersistence, ContractPersistence>(
                bundle.getBundleContext(), ContractPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}