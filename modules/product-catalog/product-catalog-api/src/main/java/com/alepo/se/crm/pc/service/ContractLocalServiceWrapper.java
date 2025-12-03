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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link ContractLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ContractLocalService
 * @generated
 */
public class ContractLocalServiceWrapper implements ContractLocalService, ServiceWrapper<ContractLocalService>
{

    public ContractLocalServiceWrapper(ContractLocalService contractLocalService)
    {
        _contractLocalService = contractLocalService;
    }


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
    @Override
    public com.alepo.se.crm.pc.model.Contract addContract(com.alepo.se.crm.pc.model.Contract contract)
    {
        return _contractLocalService.addContract(contract);
    }


    /**
     * Creates a new contract with the primary key. Does not add the contract to the
     * database.
     *
     * @param contractIndex the primary key for the new contract
     * @return the new contract
     */
    @Override
    public com.alepo.se.crm.pc.model.Contract createContract(long contractIndex)
    {
        return _contractLocalService.createContract(contractIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _contractLocalService.createPersistedModel(primaryKeyObj);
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
    @Override
    public com.alepo.se.crm.pc.model.Contract deleteContract(com.alepo.se.crm.pc.model.Contract contract)
    {
        return _contractLocalService.deleteContract(contract);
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
    @Override
    public com.alepo.se.crm.pc.model.Contract deleteContract(long contractIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _contractLocalService.deleteContract(contractIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _contractLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _contractLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _contractLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _contractLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _contractLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _contractLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _contractLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _contractLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.Contract fetchContract(long contractIndex)
    {
        return _contractLocalService.fetchContract(contractIndex);
    }


    /**
     * Finds a single contract by its name.
     *
     * @param name The name of the contract to find.
     * @return The Contract object with the specified name, or null if no match is found.
     * @throws SystemException if there is an error during the search
     *             operation. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.Contract findByName(String name) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _contractLocalService.findByName(name);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _contractLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the contract with the primary key.
     *
     * @param contractIndex the primary key of the contract
     * @return the contract
     * @throws PortalException if a contract with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.Contract getContract(long contractIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _contractLocalService.getContract(contractIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.Contract> getContracts(int start, int end)
    {
        return _contractLocalService.getContracts(start, end);
    }


    /**
     * Retrieves a list of contracts that match the given name.
     *
     * @param name The name of the contracts to retrieve.
     * @return A list of Contract objects that have the specified name.
     * @throws SystemException if there is an error accessing the data
     *             source. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.Contract> getContractsByName(String name)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _contractLocalService.getContractsByName(name);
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
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.Contract> getContractsByServiceOptionPlan(long serviceOptionIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _contractLocalService.getContractsByServiceOptionPlan(serviceOptionIndex);
    }


    /**
     * Returns the number of contracts.
     *
     * @return the number of contracts
     */
    @Override
    public int getContractsCount()
    {
        return _contractLocalService.getContractsCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _contractLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _contractLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _contractLocalService.getPersistedModel(primaryKeyObj);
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
    @Override
    public com.alepo.se.crm.pc.model.Contract updateContract(com.alepo.se.crm.pc.model.Contract contract)
    {
        return _contractLocalService.updateContract(contract);
    }


    @Override
    public ContractLocalService getWrappedService()
    {
        return _contractLocalService;
    }


    @Override
    public void setWrappedService(ContractLocalService contractLocalService)
    {
        _contractLocalService = contractLocalService;
    }

    private ContractLocalService _contractLocalService;
}