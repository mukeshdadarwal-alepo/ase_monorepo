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
package com.alepo.se.crm.rc.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link BankTypesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see BankTypesLocalService
 * @generated
 */
public class BankTypesLocalServiceWrapper implements BankTypesLocalService, ServiceWrapper<BankTypesLocalService>
{

    public BankTypesLocalServiceWrapper(BankTypesLocalService bankTypesLocalService)
    {
        _bankTypesLocalService = bankTypesLocalService;
    }


    /**
     * Activates the banks.
     *
     * @param bankIndex the bank index
     * @return Delegate Response
     * @throws SystemException the system exception
     */
    @Override
    public boolean activateBanks(String bankIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankTypesLocalService.activateBanks(bankIndex);
    }


    /**
     * Adds the bank types to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankTypesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankTypes the bank types
     * @return the bank types that was added
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.rc.model.BankTypes addBankTypes(com.alepo.se.crm.rc.model.BankTypes bankTypes)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankTypesLocalService.addBankTypes(bankTypes);
    }


    /**
     * Creates a new bank types with the primary key. Does not add the bank types to the
     * database.
     *
     * @param bankTypeIndex the primary key for the new bank types
     * @return the new bank types
     */
    @Override
    public com.alepo.se.crm.rc.model.BankTypes createBankTypes(long bankTypeIndex)
    {
        return _bankTypesLocalService.createBankTypes(bankTypeIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankTypesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Checks the association of bank with Discount Policy, Rate Plan, Service Option and
     * Credit Transfer Policy. If bank is not associated with any of these, it will not
     * de-activate the bank.
     *
     * @param bankIndex the bank index
     * @return Delegate Response
     * @throws SystemException the system exception
     */
    @Override
    public boolean deActivateBanks(String bankIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankTypesLocalService.deActivateBanks(bankIndex);
    }


    /**
     * Deletes the bank types from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankTypesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankTypes the bank types
     * @return the bank types that was removed
     */
    @Override
    public com.alepo.se.crm.rc.model.BankTypes deleteBankTypes(com.alepo.se.crm.rc.model.BankTypes bankTypes)
    {
        return _bankTypesLocalService.deleteBankTypes(bankTypes);
    }


    /**
     * Deletes the bank types with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankTypesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankTypeIndex the primary key of the bank types
     * @return the bank types that was removed
     * @throws PortalException if a bank types with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.BankTypes deleteBankTypes(long bankTypeIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankTypesLocalService.deleteBankTypes(bankTypeIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankTypesLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _bankTypesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _bankTypesLocalService.dynamicQuery();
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
        return _bankTypesLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.rc.model.impl.BankTypesModelImpl</code>.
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
        return _bankTypesLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.rc.model.impl.BankTypesModelImpl</code>.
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
        return _bankTypesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _bankTypesLocalService.dynamicQueryCount(dynamicQuery);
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
        return _bankTypesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.rc.model.BankTypes fetchBankTypes(long bankTypeIndex)
    {
        return _bankTypesLocalService.fetchBankTypes(bankTypeIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.rc.model.BankTypes> findByBankTypesByCategory(int bankCategory)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankTypesLocalService.findByBankTypesByCategory(bankCategory);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _bankTypesLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the list of active banks.
     *
     * @return the active banks
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.BankTypes> getActiveBanks() throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankTypesLocalService.getActiveBanks();
    }


    /**
     * Returns the bank category index based on bank type.
     *
     * @param bankTypeIndex the bank type index
     * @return bank category index
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public int getBankCategory(Long bankTypeIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankTypesLocalService.getBankCategory(bankTypeIndex);
    }


    /**
     * Returns the bank object via bank name. If no such bank exists, return null.
     *
     * @param bankName the bank name
     * @return the bank type
     * @throws NoSuchBankTypesException the no such bank types exception
     * @throws SystemException the system exception
     */
    @Override
    public com.alepo.se.crm.rc.model.BankTypes getBankType(String bankName)
            throws com.alepo.se.crm.rc.exception.NoSuchBankTypesException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankTypesLocalService.getBankType(bankName);
    }


    /**
     * Returns the bank types with the primary key.
     *
     * @param bankTypeIndex the primary key of the bank types
     * @return the bank types
     * @throws PortalException if a bank types with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.BankTypes getBankTypes(long bankTypeIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankTypesLocalService.getBankTypes(bankTypeIndex);
    }


    /**
     * Returns a range of all the bank typeses.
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
     * <code>com.alepo.se.crm.rc.model.impl.BankTypesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @return the range of bank typeses
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.BankTypes> getBankTypeses(int start, int end)
    {
        return _bankTypesLocalService.getBankTypeses(start, end);
    }


    /**
     * Returns the number of bank typeses.
     *
     * @return the number of bank typeses
     */
    @Override
    public int getBankTypesesCount()
    {
        return _bankTypesLocalService.getBankTypesesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _bankTypesLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _bankTypesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankTypesLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Checks whether the bank type contains bank category or not.
     *
     * @param bankIndex the bank index
     * @param bankCategory the bank category
     * @return true or false
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public boolean iskBankTypeHasCategory(long bankIndex, int bankCategory)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankTypesLocalService.iskBankTypeHasCategory(bankIndex, bankCategory);
    }


    /**
     * Updates the bank types in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankTypesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankTypes the bank types
     * @return the bank types that was updated
     */
    @Override
    public com.alepo.se.crm.rc.model.BankTypes updateBankTypes(com.alepo.se.crm.rc.model.BankTypes bankTypes)
    {
        return _bankTypesLocalService.updateBankTypes(bankTypes);
    }


    @Override
    public BankTypesLocalService getWrappedService()
    {
        return _bankTypesLocalService;
    }


    @Override
    public void setWrappedService(BankTypesLocalService bankTypesLocalService)
    {
        _bankTypesLocalService = bankTypesLocalService;
    }

    private BankTypesLocalService _bankTypesLocalService;
}