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
package com.alepo.se.crm.pc.service;

import com.alepo.se.crm.pc.model.Contract;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for Contract. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.ContractLocalServiceImpl</code> and is an access
 * point for service operations in application layer code running on the local server.
 * Methods of this service will not have security checks based on the propagated JAAS
 * credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ContractLocalService
 * @generated
 */
public class ContractLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.ContractLocalServiceImpl</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the contract to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ContractLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param contract the contract
     * @return the contract that was added
     */
    public static Contract addContract(Contract contract)
    {
        return getService().addContract(contract);
    }


    /**
     * Creates a new contract with the primary key. Does not add the contract to the
     * database.
     *
     * @param contractIndex the primary key for the new contract
     * @return the new contract
     */
    public static Contract createContract(long contractIndex)
    {
        return getService().createContract(contractIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the contract from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ContractLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param contract the contract
     * @return the contract that was removed
     */
    public static Contract deleteContract(Contract contract)
    {
        return getService().deleteContract(contract);
    }


    /**
     * Deletes the contract with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ContractLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param contractIndex the primary key of the contract
     * @return the contract that was removed
     * @throws PortalException if a contract with the primary key could not be found
     */
    public static Contract deleteContract(long contractIndex) throws PortalException
    {
        return getService().deleteContract(contractIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
    }


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.ContractModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
    }


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.ContractModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static Contract fetchContract(long contractIndex)
    {
        return getService().fetchContract(contractIndex);
    }


    /**
     * Finds a single contract by its name.
     *
     * @param name The name of the contract to find.
     * @return The Contract object with the specified name, or null if no match is found.
     * @throws SystemException if there is an error during the search
     *             operation. @AIGeneratedComment.
     */
    public static Contract findByName(String name) throws SystemException
    {
        return getService().findByName(name);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Returns the contract with the primary key.
     *
     * @param contractIndex the primary key of the contract
     * @return the contract
     * @throws PortalException if a contract with the primary key could not be found
     */
    public static Contract getContract(long contractIndex) throws PortalException
    {
        return getService().getContract(contractIndex);
    }


    /**
     * Returns a range of all the contracts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.ContractModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of contracts
     * @param end the upper bound of the range of contracts (not inclusive)
     * @return the range of contracts
     */
    public static List<Contract> getContracts(int start, int end)
    {
        return getService().getContracts(start, end);
    }


    /**
     * Retrieves a list of contracts that match the given name.
     *
     * @param name The name of the contracts to retrieve.
     * @return A list of Contract objects that have the specified name.
     * @throws SystemException if there is an error accessing the data
     *             source. @AIGeneratedComment.
     */
    public static List<Contract> getContractsByName(String name) throws SystemException
    {
        return getService().getContractsByName(name);
    }


    /**
     * Retrieves a list of contracts associated with a specific service option plan index.
     *
     * @param serviceOptionIndex The index of the service option plan used to filter
     *            contracts.
     * @return A list of Contract objects associated with the given service option plan
     *         index.
     * @throws SystemException if there is an error accessing the data
     *             source. @AIGeneratedComment.
     */
    public static List<Contract> getContractsByServiceOptionPlan(long serviceOptionIndex) throws SystemException
    {
        return getService().getContractsByServiceOptionPlan(serviceOptionIndex);
    }


    /**
     * Returns the number of contracts.
     *
     * @return the number of contracts
     */
    public static int getContractsCount()
    {
        return getService().getContractsCount();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the contract in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ContractLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param contract the contract
     * @return the contract that was updated
     */
    public static Contract updateContract(Contract contract)
    {
        return getService().updateContract(contract);
    }


    public static ContractLocalService getService()
    {
        return _service;
    }

    private static volatile ContractLocalService _service;
}